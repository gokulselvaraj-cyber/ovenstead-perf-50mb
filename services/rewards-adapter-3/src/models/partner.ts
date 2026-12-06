export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Partner {
  id: string;
  ratePercent: number;
  status: string;
  priority?: number;
  riskBand: string;
  limitAmount: number;
  reference?: string;
  effectiveDate: string;
  updatedAt: string;
  term?: number;
  accountId: string;
  expiryDate: string;
  active?: boolean;
  reasonCode: string;
  note: string;
  createdAt?: string;
  dueDate: string;
  amount: number;
  branchCode?: string;
  channel: string;
  currency: string;
  externalId?: string;
  attempts: number;
  region: string;
  approvedBy?: string;
  feeAmount: number;
  customerId: string;
  productCode?: string;
  score: number;
}
