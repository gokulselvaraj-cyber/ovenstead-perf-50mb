export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Offer {
  id: string;
  attempts: number;
  ratePercent: number;
  channel?: string;
  approvedBy: string;
  region: string;
  reference?: string;
  accountId: string;
  currency: string;
  reasonCode?: string;
  status: string;
  active: boolean;
  expiryDate?: string;
  note: string;
  term: number;
  dueDate?: string;
  score: number;
  externalId: string;
  amount?: number;
  updatedAt: string;
  priority: number;
  branchCode?: string;
  limitAmount: number;
  feeAmount: number;
  customerId?: string;
  riskBand: string;
  productCode: string;
  createdAt?: string;
  effectiveDate: string;
}
