export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Partner {
  id: string;
  score: number;
  customerId: string;
  priority?: number;
  feeAmount: number;
  region: string;
  expiryDate?: string;
  productCode: string;
  currency: string;
  note?: string;
  reference: string;
  attempts: number;
  branchCode?: string;
  updatedAt: string;
  reasonCode: string;
  effectiveDate?: string;
  riskBand: string;
  term: number;
  ratePercent?: number;
  limitAmount: number;
  channel: string;
  createdAt?: string;
  accountId: string;
  status: string;
  dueDate?: string;
  externalId: string;
  approvedBy: string;
  active?: boolean;
  amount: number;
}
