export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Partner {
  id: string;
  productCode: string;
  approvedBy: string;
  branchCode?: string;
  createdAt: string;
  accountId: string;
  effectiveDate?: string;
  score: number;
  active: boolean;
  feeAmount?: number;
  ratePercent: number;
  externalId: string;
  reasonCode?: string;
  currency: string;
  dueDate: string;
  priority?: number;
  note: string;
  term: number;
  customerId?: string;
  status: string;
  attempts: number;
  limitAmount?: number;
  amount: number;
  channel: string;
  updatedAt?: string;
  region: string;
  riskBand: string;
  reference?: string;
  expiryDate: string;
}
