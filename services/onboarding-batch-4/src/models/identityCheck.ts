export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface IdentityCheck {
  id: string;
  externalId: string;
  expiryDate: string;
  region?: string;
  customerId: string;
  status: string;
  currency?: string;
  term: number;
  amount: number;
  approvedBy?: string;
  productCode: string;
  accountId: string;
  reasonCode?: string;
  limitAmount: number;
  effectiveDate: string;
  channel?: string;
  ratePercent: number;
  branchCode: string;
  reference?: string;
  priority: number;
  updatedAt: string;
  attempts?: number;
  active: boolean;
  riskBand: string;
  score?: number;
  createdAt: string;
  feeAmount: number;
  note?: string;
  dueDate: string;
}
