export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface IdentityCheck {
  id: string;
  expiryDate: string;
  region: string;
  externalId?: string;
  term: number;
  priority: number;
  active?: boolean;
  reference: string;
  accountId: string;
  branchCode?: string;
  ratePercent: number;
  status: string;
  approvedBy?: string;
  reasonCode: string;
  currency: string;
  channel?: string;
  amount: number;
  effectiveDate: string;
  customerId?: string;
  note: string;
  limitAmount: number;
  updatedAt?: string;
  productCode: string;
  attempts: number;
  riskBand?: string;
  feeAmount: number;
  score: number;
  createdAt?: string;
  dueDate: string;
}
