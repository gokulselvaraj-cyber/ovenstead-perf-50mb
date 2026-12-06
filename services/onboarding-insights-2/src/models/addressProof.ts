export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface AddressProof {
  id: string;
  expiryDate: string;
  dueDate: string;
  accountId?: string;
  customerId: string;
  riskBand: string;
  active?: boolean;
  attempts: number;
  currency: string;
  channel?: string;
  status: string;
  note: string;
  updatedAt?: string;
  branchCode: string;
  externalId: string;
  productCode?: string;
  priority: number;
  effectiveDate: string;
  ratePercent?: number;
  score: number;
  feeAmount: number;
  amount?: number;
  reasonCode: string;
  createdAt: string;
  limitAmount?: number;
  term: number;
  approvedBy: string;
  region?: string;
  reference: string;
}
